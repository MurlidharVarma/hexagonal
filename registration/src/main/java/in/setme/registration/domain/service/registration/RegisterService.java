package in.setme.registration.domain.service.registration;

import in.setme.registration.domain.model.RegistrationModel;
import in.setme.registration.domain.port.input.Registration;
import in.setme.registration.domain.port.output.RegistrationRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService implements Registration {

    RegistrationRepositoryPort registrationRepo;

    public RegisterService(RegistrationRepositoryPort registrationRepo){
        this.registrationRepo =registrationRepo;
    }

    @Override
    public String register(RegistrationModel model) {
        this.registrationRepo.saveRegistration(model);
        return "Registered Successfully";
    }

    @Override
    public List<RegistrationModel> getRegistrations() {
        return this.registrationRepo.listRegistrations();
    }

    @Override
    public void removeAllRegistrations() {
        this.registrationRepo.removeAllRegistrations();
    }
}
