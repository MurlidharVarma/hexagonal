package in.setme.registration.domain.port.output;

import in.setme.registration.domain.model.RegistrationModel;

import java.util.List;

public interface RegistrationRepositoryPort {
    public RegistrationModel saveRegistration(RegistrationModel model);
    public List<RegistrationModel> listRegistrations();
    public void removeAllRegistrations();
}
