package com.chatapp.realtimechat.service;

import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PresenceService {
    private final Set<String> online = Collections.newSetFromMap(new ConcurrentHashMap<>());
    public void add(String u){ online.add(u); }
    public void remove(String u){ online.remove(u); }
    public Set<String> getOnline(){ return online; }
}
