package com.example.naitei.repository;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import com.example.naitei.entity.Item;
@MybatisTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class ItemMapperTest {
	@Autowired
	private ItemMapper itemMapper;
	@Test
	void findById_正常系_指定したIDのアイテムが取得できること() {
		Integer id = 1;
		Item item = itemMapper.findById(id);
		
		assertThat(item).isNotNull();
	}

}
