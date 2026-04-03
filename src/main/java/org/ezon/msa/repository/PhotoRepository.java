package org.ezon.msa.repository;

import org.ezon.msa.entity.Photo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface PhotoRepository extends JpaRepository<Photo, Long>{

	Photo[] findByProductId(Long productId); 
	
    void deleteByProductId(Long productId);
	
}
