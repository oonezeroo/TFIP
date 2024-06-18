import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'day31';
  rainbow ="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRX8R1GtHPBU-_He31z9d0d4zT4eqQhJDKlq2bTOQShJg&s";
  
  imgs: string[] = [
    "https://static.miraheze.org/greatcharacterswiki/5/5e/Anya.jpg",
    "https://a.storyblok.com/f/178900/1920x1080/21f84a6d49/e64be766aa2a3ce3811fc5a31454a0d71663339986_main.jpg/m/filters:quality(95)format(webp)",
    "https://storage.googleapis.com/cdn.vcgamers.com/news/wp-content/uploads/2023/12/Anya-Forger.jpeg",
    "https://static1.srcdn.com/wordpress/wp-content/uploads/2022/10/Anya-Forger-in-Spy-X-Family-anime.jpg"
  ]

  handleClick(text: string) {
    console.info('>>>>> image clicked:',new Date(), text);
  }
}
