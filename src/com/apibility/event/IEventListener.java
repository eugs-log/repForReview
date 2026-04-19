package com.apibility.event;

public interface IEventListener {
    default void eventFired(EventEnum event){
    }
}
