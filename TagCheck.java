import Backend.Tag;
import Backend.TagCollection;

public class TagCheck {
    public static void main(String[] args) {
        TagCollection.addTag(new Tag("trip"));
        TagCollection.addTag(new Tag("trip"));
        TagCollection.addTag(new Tag("winter"));
        if (TagCollection.getCurrentlyExistingTags().size() != 2
                || !"@trip".equals(TagCollection.getCurrentlyExistingTags().get(0).getContent())) {
            throw new AssertionError("Expected two distinct tags");
        }
        System.out.println("Tag prefix and duplicate handling passed");
    }
}
