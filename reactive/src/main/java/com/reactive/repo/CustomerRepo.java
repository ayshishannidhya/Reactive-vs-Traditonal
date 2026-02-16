package com.reactive.repo;

import com.reactive.entity.Customer;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

/*
 * Copyright (c) 2026 Ayshi Shannidhya Panda. All rights reserved.
 *
 * This source code is confidential and intended solely for internal use.
 * Unauthorized copying, modification, distribution, or disclosure of this
 * file, via any medium, is strictly prohibited.
 *
 * Project: reactive-vs-traditional
 * Author: Ayshi Shannidhya Panda
 * Created on: 16-02-2026
 */

@Repository
public interface CustomerRepo extends ReactiveCrudRepository<Customer,Integer> {
}
