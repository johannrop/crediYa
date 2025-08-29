package co.com.bancolombia.r2dbc;

import co.com.bancolombia.r2dbc.entity.UsuarioEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface MyReactiveRepository extends ReactiveCrudRepository<UsuarioEntity, Long>, ReactiveQueryByExampleExecutor<UsuarioEntity> {
    
    @Query("SELECT * FROM usuario WHERE email = :email")
    Mono<UsuarioEntity> findByEmail(String email);
    
    @Query("SELECT * FROM usuario WHERE documento_identidad = :documentoIdentidad")
    Mono<UsuarioEntity> findByDocumentoIdentidad(String documentoIdentidad);
}
