package br.com.amy.desafio_final_crud.model;

import br.com.amy.desafio_final_crud.model.enums.GunSizeEnum;
import br.com.amy.desafio_final_crud.model.request.PostGunRequest;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "guns")
@Getter
@Setter
public class Gun {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String weight;
    private String caliber;

    @Enumerated(EnumType.STRING)
    private GunSizeEnum size;

    private boolean automatic;

    private LocalDateTime created_at;

    public static Gun from(PostGunRequest request){
        Gun gun = new Gun();
        gun.setName(request.getName());
        gun.setWeight(request.getWeight());
        gun.setCaliber(request.getCaliber());
        gun.setSize(request.getSize());
        gun.setAutomatic(request.isAutomatic());
        gun.setCreated_at(LocalDateTime.now());
        return gun;
    }
}
