package bean;

import dto.RoleDto;
import entity.Roles;
import repo.RolesManager;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class RoleBean {
    @Inject
    RolesManager rolesManager;

    public List<RoleDto> getRoles() {
        List<RoleDto> roles = new ArrayList<>();
        for (Roles role : rolesManager.findAllRoles()) {
            roles.add(new RoleDto(role.getId(), role.getRole(), role.getKeterangan()));
        }
        return roles;
    }
}
