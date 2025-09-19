package in.setme.registration.adaptor.output.database;

import in.setme.registration.domain.model.RegistrationModel;
import in.setme.registration.domain.port.output.RegistrationRepositoryPort;
import lombok.Data;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RegistrationRepository implements RegistrationRepositoryPort {

    static List<RegistrationModel> regList = new ArrayList<>();

    @Override
    public RegistrationModel saveRegistration(RegistrationModel model) {
        RegistrationRepository.regList.add(model);
        return model;
    }

    @Override
    public List<RegistrationModel> listRegistrations() {
        return RegistrationRepository.regList;
    }

    @Override
    public void removeAllRegistrations() {
        RegistrationRepository.regList.clear();
    }
}
