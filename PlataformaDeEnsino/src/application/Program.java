package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Lesson;
import entities.Task;
import entities.Video;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<Lesson> list = new ArrayList<>();

		System.out.print("Quantas aulas tem o curso? ");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 1; i <= n; i++) {
			System.out.println("Dados da #a aula: " + i);
			System.out.print("Conteúdo ou tarefa (c/t)? ");
			char cr = sc.next().charAt(0);
			sc.nextLine();

			if (cr == 'c') {
				System.out.println("Título");
				String titulo = sc.nextLine();
				System.out.println("URL do video: ");
				String url = sc.nextLine();
				System.out.println("Duração em segundos: ");
				int duracao = sc.nextInt();
				sc.nextLine();
				list.add(new Video(titulo, url, duracao));
				
			} else  {
				    System.out.println("Título");
				    String titulo = sc.nextLine();
				    System.out.println("Descrição: ");
				    String descricao = sc.nextLine();
				    System.out.println("Quantidade de questões: ");
				    int qt = sc.nextInt();
				    sc.nextLine();
				    list.add(new Task(titulo, descricao, qt));
			

		           }

		
	}
		int totalDuration = 0;
		for (Lesson lesson : list) {
			totalDuration += lesson.duration();
			
		}
		
		System.out.println();
		System.out.println( "DURACAO TOTAL DO CURSO: " + totalDuration + "segundos");
		
		sc.close();

}
	
}
