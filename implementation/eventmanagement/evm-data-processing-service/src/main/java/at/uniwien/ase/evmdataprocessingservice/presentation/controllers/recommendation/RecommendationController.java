package at.uniwien.ase.evmdataprocessingservice.presentation.controllers.recommendation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @PostMapping
    public ResponseEntity<String> createRecommendations(@RequestBody RecommendationRequest request) {

        String recommendationId = "rec-1234";

        return ResponseEntity.ok().body("{\"recommendationId\": \"" + recommendationId + "\"}");
    }

    static class RecommendationRequest {
        private String userId;
        private Preferences preferences;

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public Preferences getPreferences() {
            return preferences;
        }

        public void setPreferences(Preferences preferences) {
            this.preferences = preferences;
        }
    }

    static class Preferences {
        private Integer minCapacity;
        private Boolean bookmarks;
        private List<String> tags;

        public Integer getMinCapacity() {
            return minCapacity;
        }

        public void setMinCapacity(Integer minCapacity) {
            this.minCapacity = minCapacity;
        }

        public Boolean getBookmarks() {
            return bookmarks;
        }

        public void setBookmarks(Boolean bookmarks) {
            this.bookmarks = bookmarks;
        }

        public List<String> getTags() {
            return tags;
        }

        public void setTags(List<String> tags) {
            this.tags = tags;
        }
    }
}
