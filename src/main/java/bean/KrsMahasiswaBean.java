package bean;

import dto.KrsMahasiswaDto;
import entity.KrsMahasiswa;
import entity.User;
import repo.KrsMahasiswaManager;
import repo.SkedulManager;
import repo.UserManager;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.transaction.Transactional;
import javax.ws.rs.NotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@RequestScoped
public class KrsMahasiswaBean implements Serializable {
    @Inject
    KrsMahasiswaManager krsMahasiswaManager;

    @Inject
    UserManager userManager;

    @Inject
    SkedulManager skedulManager;

    public List<KrsMahasiswaDto> getKrs(long idUser){
        User user = userManager.findUserByUserId(idUser);

        if(user==null)
            throw new NotFoundException("Pengguna tidak ditemukan");

        List<KrsMahasiswa> krsMahasiswas = krsMahasiswaManager.findKrsMahasiswaByUserId(idUser);
        List<KrsMahasiswaDto> hasil = new ArrayList<>();
        for (KrsMahasiswa krs : krsMahasiswas) {
            KrsMahasiswaDto dto = new KrsMahasiswaDto();
            dto.setId(krs.getId());
            dto.setIdUser(idUser);
            dto.setIdSkedul(krs.getSkedul().getId());
            dto.setTipeSkedul(krs.getTipeSkedul());
            dto.setKeterangan(krs.getKeterangan());
            hasil.add(dto);
        }

        return hasil;
    }

    @Transactional
    public void persist(List<KrsMahasiswa> krsMahasiswas){
        List<Long>skedulIds = new ArrayList<>();
        krsMahasiswas.forEach(krsMahasiswa -> {
            skedulIds.add(krsMahasiswa.getSkedul().getId());
        });

        for(KrsMahasiswa krsMahasiswa : krsMahasiswas){
            boolean ketemu = false;
            for(Long skedulId : skedulIds){
                if(krsMahasiswa.getSkedul().getId().equals(skedulId)){
                    ketemu = true;
                    break;
                }
            }
            if(!ketemu)
                throw new NotFoundException("idSkedul tidak ketemu");
        }
        krsMahasiswaManager.persist(krsMahasiswas);
    }

}
