/**
 * @author falvesmac
 */

package br.com.falves.Segundo_Exercicio;

import com.mongodb.MongoException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ProdutoMongoDAO implements AutoCloseable{

    private MongoClient client;
    private MongoCollection<Document> collection;

    public ProdutoMongoDAO() {
        this.client = MongoClients.create("mongodb://localhost:27017");

        MongoDatabase database = client.getDatabase("java-mongo");

        this.collection = database.getCollection("segunda_colecao");

        System.out.println("Conexão aberta e Collection Configurada!");
    }

    public void adicionar(Document produto){
        collection.insertOne(produto);
        System.out.println("Produto inserido.");
    }

    public void listarTodos(){
        System.out.println("Listando produtos:");
        collection.find().forEach(doc -> System.out.println(doc.toJson()));
    }

    @Override
    public void close() {
        if (this.client != null){
            this.client.close();
            System.out.println("Conexão fechada com sucesso.");
        }
    }

    public static void main(String[] args) {
        Document notebook = new Document("marca", "Asus").append("memoria", "16GB").append("ssd", "1tb");
        Document camiseta = new Document("marca", "Hering").append("tamanho", "p").append("cor", "Azul");

        try(ProdutoMongoDAO dao = new ProdutoMongoDAO()) {
            dao.adicionar(notebook);
            dao.adicionar(camiseta);
            dao.listarTodos();
        }
    }
}