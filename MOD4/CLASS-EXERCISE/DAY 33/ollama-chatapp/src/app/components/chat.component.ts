import { Component, OnInit } from '@angular/core';
import { Message } from '../model/message';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { OllamaService } from '../services/ollama.service';

@Component({
  selector: 'app-chat',
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.css'
})
export class ChatComponent implements OnInit{
 
  messages: Message[] = [];
  messageSent: boolean = false;
  messageForm!: FormGroup;



  constructor(private fb: FormBuilder, private ollamaSvc : OllamaService){
    this.messageForm = this.fb.group({
      text: ['', [Validators.required, Validators.minLength(3)]],
    });    
 }

  ngOnInit(): void {
    
  }

  sendMessage(){
    console.log("send message !");
    //this.messageSent = true;
    let msgValue = this.messageForm.get('text')?.value;
    console.log(msgValue);
    if(msgValue.length > 0){
       this.messageSent = true;
       this.messages.push({text: msgValue, sender: 'me', timestamp: new Date()});
       this.ollamaSvc.chatWithOllama(msgValue).then((response: any) => {
          console.log(response);
          this.messages.push({text: response, sender: 'ollama', timestamp: new Date()});
          this.messageSent = false;
      });
    }
 }
}
