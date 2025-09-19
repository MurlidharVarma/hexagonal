package in.setme.registration.adaptor.input.rest;

import in.setme.registration.domain.model.RegistrationModel;
import in.setme.registration.domain.port.input.Registration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("registration")
public class RegisterController {

    Registration registration;

    public RegisterController(Registration registration){
        this.registration = registration;
    }

    @PostMapping()
    public String register (@RequestBody RegistrationModel model){
        return this.registration.register(model);
    }

    @GetMapping()
    public ResponseEntity<List<RegistrationModel>> getRegistrations(){
        return ResponseEntity.ok(this.registration.getRegistrations());
    }

    @DeleteMapping()
    public void removeAllRegistrations(){
        registration.removeAllRegistrations();
    }
}
