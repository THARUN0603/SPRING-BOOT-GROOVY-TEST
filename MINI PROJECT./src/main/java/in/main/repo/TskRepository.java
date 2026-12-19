package in.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.main.entity.Tsk;


public interface TskRepository extends JpaRepository<Tsk, Long>{

	
}