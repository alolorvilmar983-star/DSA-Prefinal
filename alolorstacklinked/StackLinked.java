/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alolorstacklinked;

/**
 *
 * @author User
 */
public class StackLinked {
    private Node top;
    
    public StackLinked (){
        this.top = null;
    }
    
    public void push(){
    Node newNode = new Node(top);
    if (top == null) {
        top = newNode;
        return;
    }
    top.next = newNode;
    top = newNode;
    
    }
    public void pop (){
        if(!isEmpty()){
            top = top.next;
            return;
            
            
        }
    
    
    }
    public void peek (){}
    public void isfull(){}
    public void isempty (){}

    private boolean isEmpty() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
            
}
