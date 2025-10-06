/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alolorstacklinked;

/**
 *
 * @author User
 */
public class Node {
    Node prev;
    Node next;
    Object data;
    
    public Node(Object data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
