package com.apibility.event;

import java.util.*;

public class EventManager {

    private Map<EventEnum, Set<IEventListener>> listenerMap = new HashMap<>();
    private static EventManager _instance = new EventManager();

    public static final EventManager getInstance(){
        return _instance;
    }

    public void registerListener(EventEnum event, IEventListener listenerInstance){
        Set<IEventListener>  listeners = listenerMap.get(event);
        if(listeners == null){
            listeners = new HashSet<>();
            listenerMap.put(event, listeners);
        }
        listeners.add(listenerInstance);
    }

    public void fireEvent(EventEnum event){
        Set<IEventListener> listeners = listenerMap.get(event);
        if(listeners == null){
            return;
        }

        listeners.forEach(listener -> listener.eventFired(event));

    }


}
