/**
 * @author falvesmac
 */

package br.com.falves.Primeiro_Exercicio;

import com.mongodb.MongoException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Date;

public class ConexaoSimples {
    public static void main(String[] args) {

        try(MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase database = mongoClient.getDatabase("java-mongo");
            System.out.println("Conexão feita com sucesso!");

            try {
                Document doc = new Document("nome", "Teste de Conexão")
                        .append("data", new Date())
                        .append("sucesso", true);

                database.getCollection("primeira_colecao").insertOne(doc);
                System.out.println("Documento de teste inserido com sucesso.");
            } catch (MongoException e){
                System.out.println(e.getMessage());
            }
        } catch (MongoException e){
            System.out.println(e.getMessage());
        }

    }
}