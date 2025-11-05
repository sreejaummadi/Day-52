package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProcessingMechanismExample {

	public static void main(String[] args) {
		List<Integer>numbers=Arrays.asList(5,10,15,20,25,27,30,35,38,40,49,50);
		List<String> names=Arrays.asList("Ravi","Priya","Arjun","Deepa","Anil","Bhavana","Krisha","Vijay");
		//collect()
		List<Integer>evennums=numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println("Even Numbers : "+evennums);
		List<Integer>oddnums=numbers.stream().filter(n->n%2!=0).collect(Collectors.toList());
		System.out.println("Odd Numbers : "+oddnums);
		//numbers greater than 25
		List<Integer>greaternums=numbers.stream().filter(n->n>25).collect(Collectors.toList());
		System.out.println("Number Greater than 25 : "+greaternums);
		//names length more than 4
		List<String>str=names.stream().filter(name->name.length()>4).collect(Collectors.toList());
		System.out.println("Names with length greater than 4 : "+str);
		//names starts with a
		List<String>str1=names.stream().filter(name->name.startsWith("A")).collect(Collectors.toList());
		System.out.println("Names start with A : "+str1);
		//names contains a
		List<String>str2=names.stream().filter(name->name.toLowerCase().contains("b")).collect(Collectors.toList());
		System.out.println("Names start with A : "+str2);
	
		//count()
		System.out.println("Count Examples");
		System.out.println("Count of even number: "+numbers.stream().filter(n->n%2==0).count());
		System.out.println("Count Name with length greater than 4: "+names.stream().filter(name->name.length()>4).count());
		
		//sorted()
		System.out.println("Name in Assending order: "+names.stream().sorted().collect(Collectors.toList()) );
		System.out.println("Decending order: "+names.stream().sorted((s1,s2)->-s1.compareTo(s2)).collect(Collectors.toList()));
		System.out.println("Min Number : "+numbers.stream().min((i1,i2)->i1.compareTo(i2)).get());
		System.out.println("Max Names : "+names.stream().max((s1,s2)->s1.compareTo(s2)).get());
		
		//stream.of()
		Stream.of(10,20,30,40,50).filter(n->n>20).forEach(System.out::println);
		Stream.of("Sreeja","siri","Keerthi").sorted().forEach(System.out::println);
	}

}
