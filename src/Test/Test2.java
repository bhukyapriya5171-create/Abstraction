package Test;

import java.util.Arrays;
import java.util.Scanner;


public class Test2 {

	public static void main(String[] args) {
		    Scanner sc=new Scanner (System.in);
				System.out.println("enter employee name:");
				String name=sc.next();
				System.out.println("enter employee id:");
				int id=sc.nextInt();
				System.out.println("enter department:");
				String dep=sc.next();
				System.out.println("enter project name:");
				String proname=sc.next();
				System.out.println("enter projetc role:");
				String role=sc.next();
				System.out.println("enter 3 monthly performace scores:");
				int[] score=new int[3];
				for(int i=0;i<score.length;i++) {
					System.out.println("month-:"+(i+1));
					score[i]=sc.nextInt();
					
					
				}
				ProjectEmployee emp=new ProjectEmployee(name,id,dep,proname,role,score);
				boolean a=true;
				do {
					System.out.println("=========menu========");
					System.out.println("1.update project role");
					System.out.println("2.update project name");
					System.out.println("3.view employee profile");
					System.out.println("4.view average performance");
					System.out.println("5.exit");
					System.out.println("select any option");
					int option=sc.nextInt();
					sc.nextLine();
					switch(option) {
					case 1:
						System.out.println("enter new role:");
						String newRole=sc.nextLine();
						emp.updateProjectRole(newRole);
						break;
					case 2:
						System.out.println("enter project name to update:");
						String projectName=sc.nextLine();
						emp.updateProjectName(projectName);
						break;
					case 3:
						emp.viewEmployeeProfile();
						break;
					case 4:
						System.out.println(Arrays.toString(score));
						
						int sum=0;
						for(int i:score) {
							sum+=i;
							
						}
						System.out.println("average performance:"+(sum/3));
						break;
					case 5:
						System.out.println("thank you");
						a=false;
					default:
						System.out.println("please enter valid option");
					}
				}while(a);
				
            sc.close();
			}

		}