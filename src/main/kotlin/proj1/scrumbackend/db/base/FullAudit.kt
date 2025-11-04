package proj1.scrumbackend.db.base

import proj1.scrumbackend.db.model.user.User
import jakarta.persistence.Column
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MappedSuperclass
import java.time.ZonedDateTime

@MappedSuperclass
abstract class FullAudit(
    @Column(name = "create_date", columnDefinition = "TIMESTAMPTZ")
    var createDate: ZonedDateTime? = null,

    @Column(name = "update_date", columnDefinition = "TIMESTAMPTZ")
    var updateDate: ZonedDateTime? = null,

    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="create_by_id", referencedColumnName = "user_id")
    var createBy: User? = null,

    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="update_by_id", referencedColumnName = "user_id")
    var updateBy: User? = null,
)