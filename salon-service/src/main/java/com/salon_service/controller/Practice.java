package com.salon_service.controller;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Practice {

    public static void main(String[] args){

        List<Emp> detail= Arrays.asList(

        new Emp(1,"sk","it","hyderabad", 2380.00),
        new Emp(2,"kumar","finance","patna", 2400.00),
        new Emp(3,"baiju","hr","lucknow",2500.00),
        new Emp(4,"laptop","finance","hyderabad",2600.00),
        new Emp(5,"mobile","it","nepal",2700.00),
        new Emp(5,"mobile","hr","nepal",2800.00)

        );

        Stream<Emp> streamEmp=detail.stream();
      //  streamEmp.forEach(System.out::println);
        List<String> name=detail.stream().map(Emp::getName).toList();
      //  System.out.println(name);

        List<String> locationEmp=detail.stream().filter(e->e.getLocation().equals("hyderabad")).map(Emp::getName).toList();
     //   System.out.println(locationEmp);

        Map<String, Long> elist = detail.stream().collect(Collectors.groupingBy(Emp::getDept, Collectors.counting()));
     //   System.out.println(elist);

        Map<String, Optional<Emp>> maxSalary = detail.stream().collect(Collectors.groupingBy(Emp::getDept, Collectors.maxBy(Comparator.comparing(Emp::getSalary))));
       // System.out.println(maxSalary);

        Map<String, Optional<Double>> secondMax=detail
                .stream()
                .collect(Collectors.groupingBy(Emp::getDept, Collectors.collectingAndThen(Collectors.toList(),list->list
                        .stream()
                        .map(Emp::getSalary)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst())));

        Optional<Emp> dou=detail.stream().sorted(Comparator.comparingDouble(Emp::getSalary).reversed()).skip(1).findFirst();
        dou.ifPresent(System.out::println);


  }
}
