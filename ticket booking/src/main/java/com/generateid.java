package com;

import java.security.SecureRandom;

public class generateid 
{
	private static final String gcharacters="abcdefghijklmnopqrstuvwxyz0123456789";
	private static final String characters="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final SecureRandom random=new SecureRandom();
	
	public static String generateRandomString(int length)
	{
		StringBuilder sb=new StringBuilder(); 
		for(int i=0;i<length;i++)
		{
			int index=random.nextInt(gcharacters.length());
			sb.append(gcharacters.charAt(index));
		}
		return sb.toString();
	}
	public static String generateRandomuserString(int length)
	{
		StringBuilder sb=new StringBuilder(); 
		for(int i=0;i<length;i++)
		{
			int index=random.nextInt(characters.length());
			sb.append(characters.charAt(index));
		}
		return sb.toString();
	}

}
