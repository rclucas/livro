package br.com.rcl.livro;

import br.com.rcl.livro.principal.Principal2;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LivroApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(LivroApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal2 principal = new Principal2();
		principal.exibeMenu();
	}
}
