package pe.edu.unjfsc.smartgovbackend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import pe.edu.unjfsc.smartgovbackend.entity.*;
import pe.edu.unjfsc.smartgovbackend.enums.EstadoExpediente;
import pe.edu.unjfsc.smartgovbackend.repository.*;

import java.time.LocalDateTime;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final OficinaRepository oficinaRepository;
    private final PersonalEspecialistaRepository personalEspecialistaRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final AdministradoRepository administradoRepository;
    private final ExpedienteGeneralRepository expedienteGeneralRepository;
    private final ArchivoFisicoCentralRepository archivoFisicoCentralRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(OficinaRepository oficinaRepository,
                          PersonalEspecialistaRepository personalEspecialistaRepository,
                          TipoDocumentoRepository tipoDocumentoRepository,
                          AdministradoRepository administradoRepository,
                          ExpedienteGeneralRepository expedienteGeneralRepository,
                          ArchivoFisicoCentralRepository archivoFisicoCentralRepository,
                          UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.oficinaRepository = oficinaRepository;
        this.personalEspecialistaRepository = personalEspecialistaRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
        this.administradoRepository = administradoRepository;
        this.expedienteGeneralRepository = expedienteGeneralRepository;
        this.archivoFisicoCentralRepository = archivoFisicoCentralRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        if (oficinaRepository.count() == 0) {
            Oficina of = new Oficina();
            of.setCodigoOficina("OF-001");
            of.setSiglasOficiales("SG");
            of.setNombreUnidad("Secretaría General");
            oficinaRepository.save(of);
        }


        if (personalEspecialistaRepository.count() == 0) {
            Oficina of = oficinaRepository.findAll().stream().findFirst().orElse(null);
            if (of != null) {
                PersonalEspecialista pe = new PersonalEspecialista();
                pe.setCodigoEmpleado("EMP-100");
                pe.setNombreCompleto("Ing. Carlos Mendoza");
                pe.setCargo("Especialista Documentario");
                pe.setOficina(of);
                personalEspecialistaRepository.save(pe);
            }
        }


        if (tipoDocumentoRepository.count() == 0) {
            TipoDocumento t1 = new TipoDocumento();
            t1.setNombreTipoDocumento("Carta Solicitud");
            tipoDocumentoRepository.save(t1);

            TipoDocumento t2 = new TipoDocumento();
            t2.setNombreTipoDocumento("Oficio Múltiple");
            tipoDocumentoRepository.save(t2);
        }


        if (administradoRepository.count() == 0) {
            Administrado adm = new Administrado();
            adm.setCodigoAdministrado("ADM-001");
            adm.setDniRuc("10458796541");
            adm.setNombreRazonSocial("Juan Pérez Corp");
            adm.setTelefono("987654321");
            adm.setCorreoNotificaciones("juan@perezcorp.com");
            administradoRepository.save(adm);
        }


        if (expedienteGeneralRepository.count() == 0) {
            ExpedienteGeneral exp = new ExpedienteGeneral();
            exp.setNroExpedienteAnual("EXP-2026-001");
            exp.setFechaHoraApertura(LocalDateTime.now());
            exp.setAsuntoGeneral("Trámite de Licencia de Funcionamiento");
            exp.setEstadoGlobal(EstadoExpediente.PENDIENTE);
            expedienteGeneralRepository.save(exp);
        }


        if (archivoFisicoCentralRepository.count() == 0) {
            ArchivoFisicoCentral af = new ArchivoFisicoCentral();
            af.setCodigoAlmacen("ALM-01");
            af.setNroPabellon(1);
            af.setNroEstante(2);
            af.setNroCajaFisica(3);
            archivoFisicoCentralRepository.save(af);
        }


        if (usuarioRepository.count() == 0) {
            Usuario usr = new Usuario();
            usr.setUsername("carlos");
            usr.setPassword(passwordEncoder.encode("123456"));
            usr.setRol("ROLE_ESPECIALISTA");
            usuarioRepository.save(usr);

            Usuario usrAdmin = new Usuario();
            usrAdmin.setUsername("admin");
            usrAdmin.setPassword(passwordEncoder.encode("admin"));
            usrAdmin.setRol("ROLE_ADMIN");
            usuarioRepository.save(usrAdmin);
        }
    }
}

