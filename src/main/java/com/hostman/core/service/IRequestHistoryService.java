package com.hostman.core.service;

import com.hostman.core.entity.HttpRequest;

import java.util.List;

public interface IRequestHistoryService {

        void save(HttpRequest request);
        List<HttpRequest> getAllHistory();
        void deleteById(Long id);
    }

