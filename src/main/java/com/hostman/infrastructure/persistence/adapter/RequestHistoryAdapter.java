package com.hostman.infrastructure.persistence.adapter;

import com.hostman.core.entity.HttpRequest;
import com.hostman.core.service.IRequestHistoryService;
import com.hostman.infrastructure.persistence.entity.RequestEntity;
import com.hostman.infrastructure.persistence.repository.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RequestHistoryAdapter implements IRequestHistoryService {

    @Autowired
    private RequestRepository repository;


    @Override
    public void save(HttpRequest request) {
        RequestEntity entity = new RequestEntity(
                request.getUrl(),
                request.getMethod(),
                request.getBody()
        );
        repository.save(entity);
    }
    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<HttpRequest> getAllHistory() {
        List<RequestEntity> entities = repository.findAll();
        List<HttpRequest> domainList = new ArrayList<>();

        for (RequestEntity entity : entities) {
            domainList.add(new HttpRequest(entity.getId(), entity.getUrl(), entity.getMethod(), entity.getBody()));
        }
        return domainList;
    }
}
