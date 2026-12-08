package com.spring.app.model.oracle;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.spring.app.domain.GenieMusicDTO;

@Mapper
public interface GenieMusicDAO {

	List<GenieMusicDTO> musicList();
	
}
