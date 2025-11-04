package proj1.scrumbackend.db.model.user

import proj1.scrumbackend.db.base.FullAudit
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID


@Entity
@Table
data class User (
    @Id
    @Column (name = "user_id")
    var userId: UUID=UUID.randomUUID(),

    @Column
    var UserName: String,

    @Column
    var photo: Long? = null, //blob

    @Column
    var email: String , //Email

    @Column
    var password: String,


    ): FullAudit()
