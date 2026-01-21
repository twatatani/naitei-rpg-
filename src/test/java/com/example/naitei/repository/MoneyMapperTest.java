package com.example.naitei.repository;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import com.example.naitei.entity.Money;
@MybatisTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class MoneyMapperTest {
	@Autowired
	private MoneyMapper moneyMapper;

	@Test
	void balanceInquiry_残高参照確認() {
		Integer id = 1;
		Money money = moneyMapper.balanceInquiry(id);
		assertThat(money).isNotNull();
	}

}
