package com.feedback.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.feedback.model.Feedback;
import com.feedback.util.DBConnection;



public class FeedbackDAOImpl implements FeedbackDAO {

	public boolean addFeedback(Feedback feedback) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        if (con == null) {
	            System.out.println("Database connection is null!");
	            return false;
	        }

	        String sql = "INSERT INTO feedback(customername,email,rating,comments) VALUES (?,?,?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, feedback.getCustomername());
	        ps.setString(2, feedback.getEmail());
	        ps.setInt(3, feedback.getRating());
	        ps.setString(4, feedback.getComments());

	        int rows = ps.executeUpdate();
	        System.out.println("Rows inserted = " + rows);

	        status = rows > 0;

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}

public List<Feedback> getAllFeedbacks() {
	List<Feedback> list=new ArrayList<>();
	try {
		 Connection con=DBConnection.getConnection();
		 String sql="SELECT * FROM feedback";
		 PreparedStatement ps=con.prepareStatement(sql);
		 ResultSet rs=ps.executeQuery();
		 while(rs.next()) {
			 	Feedback f= new Feedback(
			 			rs.getInt("feedbackid"),
			 			rs.getString("customername"),
			 			rs.getString("email"),
			 			rs.getInt("rating"),
			 			rs.getString("comments")
			 			);
			 	list.add(f);
		 }
		 con.close();
	}catch(Exception e){
		e.printStackTrace();
	}
	return list;
}

public Feedback getFeedbackById(int id) {
    Feedback f=null;
    try {
		 Connection con=DBConnection.getConnection();
		 String sql="SELECT * FROM feedback WHERE feedbackid=?";
		 PreparedStatement ps =con.prepareStatement(sql);
		 ps.setInt(1, id);
		 ResultSet rs=ps.executeQuery();
		 if(rs.next()) {
			 f=new Feedback(
					 rs.getInt("feedbackid"),
                     rs.getString("customername"),
                     rs.getString("email"),
                     rs.getInt("rating"),
                     rs.getString("comments")
					 );
		 }
		 con.close();
    }catch(Exception e) {
    	e.printStackTrace();
    }
	return f;
}

public boolean updateFeedback(Feedback feedback) {
    boolean status=false;
    try {
        Connection con = DBConnection.getConnection();
        String sql="UPDATE feedback SET customername=?, email=?, rating=?, comments=? WHERE feedbackid=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, feedback.getCustomername());
        ps.setString(2, feedback.getEmail());
        ps.setInt(3, feedback.getRating());
        ps.setString(4, feedback.getComments());
        ps.setInt(5, feedback.getFeedbackid());

        status = ps.executeUpdate() > 0;
        con.close();

    }catch(Exception e) {
    	e.printStackTrace();
    }
	return status;
}


public boolean deleteFeedback(int id) {
	boolean status = false;

    try {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM feedback WHERE feedbackid=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        status = ps.executeUpdate() > 0;
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return status;
}


}