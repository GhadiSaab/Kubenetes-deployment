package xyz.lange.do3.cms.repo;

import io.quarkus.logging.Log;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import org.apache.commons.io.FileUtils;
import xyz.lange.do3.cms.model.CmsPageMongo;
import xyz.lange.do3.core.model.CmsPage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class CmsRepo implements PanacheMongoRepository<CmsPageMongo> {

    @ConfigProperty(name = "file.test")
    String testPath;

    public Map<String, String> getListOfPages() {
        List<CmsPageMongo> cmsPageMongos = listAll();
        Map<String, String> map = new HashMap<>();
        for (CmsPageMongo cmsPageMongo : cmsPageMongos) {
            map.put(cmsPageMongo.getId(), cmsPageMongo.getName());
        }
        map.put("0", "test");
        return map;
    }

    public CmsPage getPage(String id) throws IOException {
        if (id.equals("0")) {
            CmsPage cmsPage = new CmsPage();
            cmsPage.setId("0");
            cmsPage.setName("test");
            File file = new File(testPath);
            String s = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
            cmsPage.setContentInJson(s);
            return cmsPage;
        } else {
            String query = "{_id:\"" + id + "\"}";
            CmsPageMongo cmsPageMongo = find(query).firstResult();
            if (cmsPageMongo == null) {
                return new CmsPage();
            }
            CmsPage cmsPage = new CmsPage();
            cmsPage.setId(cmsPageMongo.getId());
            cmsPage.setName(cmsPageMongo.getName());
            cmsPage.setContentInJson(cmsPageMongo.getContentInJson());
            return cmsPage;
        }
    }

    public Boolean writePage(String id, CmsPage cmsPage) {
        try {
            if (id.equals("0")) {
                Log.info("no writting for Test page");
                return true;

            }
            CmsPageMongo cmsPageMongo = new CmsPageMongo(id, cmsPage);
            this.persistOrUpdate(cmsPageMongo);
            return true;
        } catch (Exception e) {
            Log.error(e);
            return false;
        }

    }

    public Boolean deletePage(String id) {
        try {
            String query = "{_id:\"" + id + "\"}";
            Log.info("delete: " + query);
            delete(query);
            return true;
        } catch (Exception e) {
            Log.error(e);
            return false;
        }
    }
}
