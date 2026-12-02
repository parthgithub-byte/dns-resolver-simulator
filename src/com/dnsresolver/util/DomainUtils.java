package com.dnsresolver.util;

// class is final to make it immutable
public final class DomainUtils {
    private DomainUtils(){
        // empty constructor, nobody can create its objects
    }

    // making the methods static as they do not need an object to work/ to call them
    public static String[] splitLabels(String domain){
        return domain.split("\\.");
    }
    // eg: "www.google.com" -> ["www", "google", "com"]

    // DNS reads a name from Rght to Left, so reverse the string array above
    public static String[] reverse(String[] labels){
        String[] copy = labels.clone();
        int left = 0, right = copy.length - 1;
        while (left<right){
            String temp=copy[left];
            copy [left] = copy[right];
            copy[right] = temp;
            left++;
            right--;
        }
        return copy;
    }

    // Top-Level Domain = last label
    public static String getTld(String domain){
        String labels[] = splitLabels(domain);
        return labels[labels.length - 1];
    }

    // valid IPV4: exactly 4 parts, each a number 0-255
    public static boolean isValidIPv4(String ip){
        if (ip==null) return false;
        String[] parts = ip.split("\\.", -1);
        if (parts.length!=4) return false;
        for (String part : parts){
            if (part.isEmpty() || part.length()>3) return false;
            for (char c: part.toCharArray()){
                if(!Character.isDigit(c)) return false;
            }
            int value = Integer.parseInt(part);
            if (value>255) return false;
        }
        return true;
    }
}