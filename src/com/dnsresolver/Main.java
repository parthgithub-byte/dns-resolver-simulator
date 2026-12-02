package com.dnsresolver;

import com.dnsresolver.model.DnsRecord;
import com.dnsresolver.server.HostsTable;
import com.dnsresolver.util.DomainUtils;

import java.util.Scanner;

public class Main{
    private static Scanner sc = new Scanner(System.in);
    private static HostsTable hosts = new HostsTable();

    public static void main (String[] args){
        System.out.println("== DNS Resolver Simulator - Stage 1: Flat Lookup");
        boolean running = true;
        while (running){
            System.out.println();
            System.out.println("1. Lookup a website");
            System.out.println("2. Show all known websites");
            System.out.println("3. Add a new website");
            System.out.println("4. Break a domain into labels");
            System.out.println("0. Exit");
            int choice = readInt("Enter choice: ");
            switch(choice){
                case 1: lookUpWebsite(); break;
                case 2: showAll() ; break;
                case 3: addWebsite(); break;
                case 4: explainLabels(); break;
                case 0: running = false; break;
                default: 
                System.out.println("Invalid choice, try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void lookUpWebsite(){
        String domain = readLine("Website name: ");
        if (domain.isEmpty()){
            System.out.println("Please type a website name.");
            return;
        }
        DnsRecord record = hosts.lookup(domain);
        if(record!=null){
            System.out.println("Found: " + record);
        } else{
            System.out.println("'"+domain+"' is not in the table (real DNS would say NXDOMAIN).");
        }
    }

    private static void showAll(){
        System.out.println("Known websites ("+hosts.size()+"):");
        for (DnsRecord r : hosts.allRecords()){
            System.out.println(" " + r);
        }
    }

    private static void addWebsite(){
        String domain = readLine("Domain name: ").toLowerCase();
        if (domain.isEmpty() || !domain.contains(".")){
            System.out.println("A domain needs at least one dot, eg: example.com");
            return;
        }
        int ttl = readInt("TTL in seconds: ");
        if (ttl < 0){
            System.out.println("TTL must be a positive number.");
            return;
        }

        String ip = readLine("IPV4 address: ");
        if (!DomainUtils.isValidIPv4(ip)){
            System.out.println("Invalid IPV4 address.");
            return;
        }

        boolean existed = hosts.contains(domain);
        hosts.add(domain, ip, ttl);
        System.out.println(existed? "Updated " + domain : "Added " + domain);
    }

    private static void explainLabels(){
        String domain = readLine("Domain name: ");
        if (domain.isEmpty()) return;
        String[] labels = DomainUtils.splitLabels(domain);
        System.out.println("Labels (left to right): "+String.join(" | ", labels));
        System.out.println("DNS reads right to left: " + String.join(" -> ", DomainUtils.reverse(labels)));
        System.out.println("Top-level domain (TLD): " + DomainUtils.getTld(domain));
    }

    private static String readLine(String prompt){
        System.out.print(prompt);
        if(!sc.hasNextLine()) return "";
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        String line = readLine(prompt);
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}