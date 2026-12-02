package com.dnsresolver.model;

public class DnsRecord{
    private final String domain;
// eg: www.google.com
    private final String ipAddress;
// eg: 142.250.183.4
    private final int ttlSeconds;
// time to live : time for caching this answer

    public DnsRecord(String domain, String ipAddress, int ttlSeconds){
        this.domain = domain;
        this.ipAddress = ipAddress;
        this.ttlSeconds = ttlSeconds;
    }

    public String getDomain(){
        return domain;
    }

    public String getIpAddress(){
        return ipAddress;
    }

    public int getTtlSeconds(){
        return ttlSeconds;
    }

    @Override
    public String toString(){
        return String.format("%-25s -> %-16s (TTL %ds)", domain, ipAddress, ttlSeconds);
    }
}

