package com.example.naitei.repository;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import com.example.naitei.entity.Thing;
@MybatisTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class ThingMapperTest {
	@Autowired
	private ThingMapper thingMapper;
	@Test
	void findById_正常系_指定したIDの品物が取得できること() {
		Integer id = 1;
		Thing thing = thingMapper.findById(id);
		
		assertThat(thing).isNotNull();
	}

}
