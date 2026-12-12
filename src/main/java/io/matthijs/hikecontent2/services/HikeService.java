package io.matthijs.hikecontent2.services;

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