/**
 * @author falvesmac
 */

package br.com.falves.Projeto_Modulo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.InsertOneResult;
import org.bson.BsonObjectId;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;

public class SocialMediaDAO implements AutoCloseable{
    private MongoClient client;
    private MongoCollection<Document> collection;

    public SocialMediaDAO() {
        this.client = MongoClients.create("mongodb://localhost:27017");

        MongoDatabase database = client.getDatabase("java-mongo");

        this.collection = database.getCollection("terceira_colecao");

        System.out.println("Conexão aberta e Collection Configurada!");
    }

    public ObjectId criarPost(String autor, String texto){
        Document doc = new Document("autor", autor)
                .append("texto", texto)
                .append("likes", 0)
                .append("comentarios", new ArrayList<>());

        collection.insertOne(doc);
        return doc.getObjectId("_id");
    }

    public void curtirPost(ObjectId id){
        collection.updateOne(Filters.eq("_id", id), Updates.inc("likes", 1));
    }

    public void comentarPost(ObjectId id, String autor, String comentario){
        Document novoComentarioDoc = new Document("autor", autor)
                .append("comentario", comentario);
        collection.updateOne(Filters.eq("_id", id), Updates.push("comentarios", novoComentarioDoc));
    }

    public void listarTimeline(){
        collection.find().forEach(post -> System.out.println(post.toJson()));
    }

    @Override
    public void close() {
        if (this.client != null){
            this.client.close();
            System.out.println("Conexão fechada com sucesso.");
        }
    }

    public static void main(String[] args) {
        try(SocialMediaDAO socialMediaDAO = new SocialMediaDAO()) {
            ObjectId idPost = socialMediaDAO.criarPost("Rafael", "Teste post 1");

            for (int i = 0; i < 3; i++) {
                socialMediaDAO.curtirPost(idPost);
                System.out.println(i);
            }

            socialMediaDAO.comentarPost(idPost, "Thiago", "Post Top.");
            socialMediaDAO.comentarPost(idPost, "Ana", "Compartilhei.");
            socialMediaDAO.listarTimeline();
        }
    }
}