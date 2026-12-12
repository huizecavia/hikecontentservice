package io.matthijs.hikecontent2.model;


import java.util.List;
import com.contentful.java.cda.CDAAsset;


@ContentfulEntryModel("hike")
public class HikeContentModel {

    @ContentfulField
    String titel;

    @ContentfulField
    String datumUitvoering;

    @ContentfulField
    Object beschrijving;

    @ContentfulField
    List<CDAAsset> route;

    @ContentfulField
    List<CDAAsset> pictures;
}