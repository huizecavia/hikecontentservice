package io.matthijs.hikecontent2.controller;

@RestController
public class HikeController {

    HikeService hikeService;

    public HikeController(HikeService hikeService) {
        this.hikeService = hikeService;
    }

    @GetMapping("/hikes")
    public List<HikeContentModel> getAllHikes() {
        return hikeService.getAllHikes();
    }
}
