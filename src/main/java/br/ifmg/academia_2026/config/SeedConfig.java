package br.ifmg.academia_2026.config;

import br.ifmg.academia_2026.constants.StatusAluno;
import br.ifmg.academia_2026.constants.StatusMatricula;
import br.ifmg.academia_2026.constants.StatusPlano;
import br.ifmg.academia_2026.constants.StatusTreino;
import br.ifmg.academia_2026.entities.Aluno;
import br.ifmg.academia_2026.entities.Exercicio;
import br.ifmg.academia_2026.entities.Matricula;
import br.ifmg.academia_2026.entities.Plano;
import br.ifmg.academia_2026.entities.Role;
import br.ifmg.academia_2026.entities.Treino;
import br.ifmg.academia_2026.entities.Usuario;
import br.ifmg.academia_2026.repositories.AlunoRepository;
import br.ifmg.academia_2026.repositories.ExercicioRepository;
import br.ifmg.academia_2026.repositories.MatriculaRepository;
import br.ifmg.academia_2026.repositories.PlanoRepository;
import br.ifmg.academia_2026.repositories.RoleRepository;
import br.ifmg.academia_2026.repositories.TreinoRepository;
import br.ifmg.academia_2026.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
@Profile("!test")
public class SeedConfig {

    @Bean
    CommandLineRunner seed(RoleRepository roleRepository,
                           UsuarioRepository usuarioRepository,
                           AlunoRepository alunoRepository,
                           PlanoRepository planoRepository,
                           MatriculaRepository matriculaRepository,
                           TreinoRepository treinoRepository,
                           ExercicioRepository exercicioRepository,
                           PasswordEncoder passwordEncoder) {
        return args -> {
            Role admin = getOrCreateRole(roleRepository, "ROLE_ADMIN");
            Role professorRole = getOrCreateRole(roleRepository, "ROLE_PROFESSOR");
            Role recepcionistaRole = getOrCreateRole(roleRepository, "ROLE_RECEPCIONISTA");

            if (usuarioRepository.count() == 0) {
                Usuario adminUser = new Usuario(null, "Administrador", "admin@academia.com", passwordEncoder.encode("admin123"));
                adminUser.addRole(admin);
                usuarioRepository.save(adminUser);

                Usuario professor = new Usuario(null, "Professor Padrao", "professor@academia.com", passwordEncoder.encode("prof123"));
                professor.addRole(professorRole);
                usuarioRepository.save(professor);

                Usuario recepcionista = new Usuario(null, "Recepcionista Padrao", "recepcao@academia.com", passwordEncoder.encode("123456"));
                recepcionista.addRole(recepcionistaRole);
                usuarioRepository.save(recepcionista);
            }

            if (alunoRepository.count() == 0) {
                alunoRepository.save(new Aluno(null, "Joao Silva", "12345678909", "joao@email.com",
                        "(37) 99999-0001", LocalDate.of(2000, 5, 20), StatusAluno.ATIVO));
                alunoRepository.save(new Aluno(null, "Ana Souza", "98765432100", "ana@email.com",
                        "(37) 99999-0002", LocalDate.of(1998, 8, 15), StatusAluno.ATIVO));
            }

            if (planoRepository.count() == 0) {
                planoRepository.save(new Plano(null, "Plano Mensal", "Acesso livre por 30 dias",
                        new BigDecimal("99.90"), 1, StatusPlano.ATIVO));
                planoRepository.save(new Plano(null, "Plano Trimestral", "Acesso livre por 3 meses",
                        new BigDecimal("269.90"), 3, StatusPlano.ATIVO));
            }

            Aluno aluno = alunoRepository.findAll().getFirst();
            Plano plano = planoRepository.findAll().getFirst();
            Usuario professor = usuarioRepository.findByEmail("professor@academia.com").orElseThrow();

            if (matriculaRepository.count() == 0) {
                matriculaRepository.save(new Matricula(null, aluno, plano, LocalDate.now(),
                        LocalDate.now().plusMonths(plano.getDuracaoMeses()), StatusMatricula.ATIVA));
            }

            Treino treino;
            if (treinoRepository.count() == 0) {
                treino = treinoRepository.save(new Treino(null, aluno, professor, "Hipertrofia iniciante",
                        "Ganho de massa muscular com seguranca", StatusTreino.ATIVO));
            } else {
                treino = treinoRepository.findAll().getFirst();
            }

            if (exercicioRepository.count() == 0) {
                exercicioRepository.save(new Exercicio(null, treino, "Supino reto", "Peitoral",
                        4, 12, 30.0, "Manter controle na descida"));
                exercicioRepository.save(new Exercicio(null, treino, "Agachamento livre", "Pernas",
                        4, 10, 40.0, "Atencao a postura"));
                exercicioRepository.save(new Exercicio(null, treino, "Puxada alta", "Costas",
                        3, 12, 35.0, "Contrair escapulas"));
            }
        };
    }

    private Role getOrCreateRole(RoleRepository roleRepository, String nome) {
        Role role = roleRepository.findByNome(nome);
        if (role == null) {
            role = roleRepository.save(new Role(null, nome));
        }
        return role;
    }
}
