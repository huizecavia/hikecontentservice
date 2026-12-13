package io.matthijs.hikecontent2.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.contentful.java.cda.CDAClient;

import io.matthijs.hikecontent2.model.HikeContentModel;

@Service
public class HikeService {

    private final CDAClient client;

    public HikeService(CDAClient client) {
        this.client = client;
    }

    public List<HikeContentModel> getAllHikes() {

        CachingSpace space =
                CachingCDAClient.create(client)
                        .sync();

        return space.entries(HikeContentModel.class);
    }
}