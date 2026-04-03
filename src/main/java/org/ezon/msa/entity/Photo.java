package org.ezon.msa.entity;

import java.time.LocalDateTime;

import org.ezon.msa.enums.ProductStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//사진 프로필 추가.
@Entity
@Table(name = "photo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Photo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "photo_id", nullable = false)
	private Long photoId;

	@Column(name = "photo_name", nullable = false)
	private String photoName;
	
	@Column(name = "photo_path", nullable = false)
	private String photoPath;
	
	@Column(name = "photo_category", nullable = false)
	private String photoCategory;
	
	@Column(name = "product_id", nullable = false)
	private Long productId;

}
