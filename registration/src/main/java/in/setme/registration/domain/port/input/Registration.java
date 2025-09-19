package in.setme.registration.domain.port.input;

import in.setme.registration.domain.model.RegistrationModel;

import java.util.List;

public interface Registration {
    public String register(RegistrationModel model);
    public List<RegistrationModel> getRegistrations();
    public void removeAllRegistrations();
}
