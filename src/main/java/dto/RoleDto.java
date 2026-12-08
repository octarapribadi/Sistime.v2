package dto;

public class RoleDto {
    private final Long id;
    private final String role;
    private final String keterangan;

    public RoleDto(Long id, String role, String keterangan) {
        this.id = id;
        this.role = role;
        this.keterangan = keterangan;
    }

    public Long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getKeterangan() {
        return keterangan;
    }
}
