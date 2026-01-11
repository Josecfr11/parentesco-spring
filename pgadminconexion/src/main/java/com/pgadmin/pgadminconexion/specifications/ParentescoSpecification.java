package com.pgadmin.pgadminconexion.specifications;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import com.pgadmin.pgadminconexion.entities.Parentesco;

public class ParentescoSpecification {

    public static Specification<Parentesco> filtroDinamicoParentesco(Long id, String name, Boolean status) {
        
        Specification<Parentesco> spec = Specification.allOf();
        List<Specification<Parentesco>> specs = new ArrayList<>();

        if (name != null && !name.isBlank()) {
            specs.add(likeNombre(name)); 
        }

        if (id != null && id > 0) {
            specs.add(igualId(id)); 
        }

        if (status != null) {
            specs.add(igualStatus(status));
        }

        for (Specification<Parentesco> s : specs) {
            spec = spec.and(s); // Encadena todas las condiciones
        }

        return spec;
    }

    // 1. FILTRO POR ID
    private static Specification<Parentesco> igualId(Long id) {
        // ✅ CORRECTO: Usa el nombre del atributo Java: "id"
        return (root, query, builder) -> builder.equal(root.get("id"), id);
    }

    // 2. FILTRO POR NOMBRE (Case-Insensitive)
    private static Specification<Parentesco> likeNombre(String name) {
        // ✅ CORRECTO: Usa el nombre del atributo Java: "name"
        return (root, query, builder) -> builder.like(
            builder.lower(root.get("name")), // Usa 'name' (la propiedad Java)
            "%" + name.toLowerCase() + "%"
        );
    }

    // 3. FILTRO POR STATUS
    private static Specification<Parentesco> igualStatus(Boolean status) {
        // ✅ CORRECTO: Usa el nombre del atributo Java: "status"
        return (root, query, builder) -> builder.equal(root.get("status"), status); 
    }
}