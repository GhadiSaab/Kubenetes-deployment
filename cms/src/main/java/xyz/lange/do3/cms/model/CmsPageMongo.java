package xyz.lange.do3.cms.model;

import io.quarkus.mongodb.panache.PanacheMongoEntityBase;
import io.quarkus.mongodb.panache.common.MongoEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonId;
import xyz.lange.do3.core.model.CmsPage;

@Data
@MongoEntity(collection = "cms")
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class CmsPageMongo extends PanacheMongoEntityBase {

    @BsonId
    String id;
    String name;
    String contentInJson;

    public CmsPageMongo(String id, CmsPage cmsPage) {
        this.id = id;
        name = cmsPage.getName();
        contentInJson = cmsPage.getContentInJson();
    }
}
