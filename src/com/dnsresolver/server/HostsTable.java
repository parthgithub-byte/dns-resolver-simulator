package com.dnsresolver.server;

import com.dnsresolver.model.DnsRecord;

import java.util.Collection;
import java.util.HashMap;

public class HostsTable{

    private final HashMap<String, DnsRecord> table = new HashMap<>();

    public void add(String domain, String ip, int ttl){
        String key = domain.toLowerCase();
        table.put(key, new DnsRecord(key, ip, ttl));
    }

    public HostsTable(){
        add("google.com", "142.250.183.14", 300);
        add("www.google.com", "142.250.183.4", 300);
        add("youtube.com",    "142.250.182.46", 300);
        add("github.com",     "20.207.73.82",   60);
        add("wikipedia.org",  "103.102.166.224", 600);
        add("amazon.in",      "52.95.116.115",  60);
    }

    public DnsRecord lookup(String domain){
        return table.get(domain.toLowerCase());
    }

    public boolean contains(String domain){
        return table.containsKey(domain.toLowerCase());
    }

    public Collection<DnsRecord> allRecords(){
        return table.values();
    }

    public int size(){
        return table.size();
    }
}
