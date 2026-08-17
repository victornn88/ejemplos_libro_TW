package fr.ediciones_eni.jakartaee.jpa.dal;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import fr.ediciones_eni.jakartaee.jpa.utils.Transactional;

@RequestScoped
public class DAO {

	@Inject
	EntityManager em;
	
	public DAO() {
		System.out.println("creación DAO");
	}
	
	@Transactional
	public <T> void guardad(T entidad)
	{
		try
		{
			System.out.println("inicio registro");
			System.out.println(em.hashCode());
			em.persist(entidad);
			System.out.println("fin registro");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@Transactional
	public <T> T guardar(T entidad)
	{
		entidad =em.merge(entidad);
		em.persist(entidad);
		return entidad;
	}
	@Transactional
	public <T> void eliminar(T entidad)
	{
		em.remove(entidad);
	}

	public<T> List<T> getEntidades() {
		//...
		return null;
	}
}
