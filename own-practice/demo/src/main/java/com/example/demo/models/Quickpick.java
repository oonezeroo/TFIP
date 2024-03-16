package com.example.demo.models;

public class Quickpick {


 public int startNum;
 public int endNum;
 public int count;

 

public Quickpick() {
}

public Quickpick(int startNum, int endNum, int count) {
    this.startNum = startNum;
    this.endNum = endNum;
    this.count = count;
}

public int getStartNum() {
    return startNum;
}
public void setStartNum(int startNum) {
    this.startNum = startNum;
}
public int getEndNum() {
    return endNum;
}
public void setEndNum(int endNum) {
    this.endNum = endNum;
}
public int getCount() {
    return count;
}
public void setCount(int count) {
    this.count = count;
}
@Override
public String toString() {
    return "Quickpick [startNum=" + startNum + ", endNum=" + endNum + ", count=" + count + "]";
}

 


    
}
