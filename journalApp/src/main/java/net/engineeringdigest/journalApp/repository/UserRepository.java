package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User; // Path fixed
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    // Spring field name 'userName' ke hisaab se query derive karega
    User findByUserName(String userName);

    void deleteByUserName(String name);
}