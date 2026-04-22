package com.dot.dot;

import android.app.*;
import android.os.*;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.telephony.SmsManager;
import android.widget.TextView;

import android.widget.EditText.*;
import android.widget.EditText;
import android.widget.Toast;
import android.preference.*;
import android.util.Log;
import java.util.*;
import android.util.*;
import android.*;
/*
import androidx;
import androidx.core.content.ContextCompat;
*/
/*
annoying message sending app
*/
public class MainActivity extends Activity 
{
		private EditText messageDisplay;
		private EditText numberDisplay;
		private Button mainButton;
		private EditText times;
		private EditText interval;
		
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
				
				messageDisplay = findViewById(R.id.messagePreview);
				numberDisplay = findViewById(R.id.number);
				mainButton = findViewById(R.id.mainButton);
				times = findViewById(R.id.times);
				interval = findViewById(R.id.interval);
				
				mainButton.setOnClickListener(new View.OnClickListener(){
								@Override
								public void onClick(View v) {
								Log.i("annoy","button clicked");
								/*
								if(ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)){
										
								}
								*/
										String message1 = messageDisplay.getText().toString();
										String number1 = numberDisplay.getText().toString();
										final int timesToSend1;
										final long secondInterval1;
										if(message1.equals("")){
												message1 = "hello annoyed person";
										}
										if(number1.equals("")){
												number1 = "9023857692";
										}
										if(times.getText().toString().equals("")){
												timesToSend1 = 2;
										} else{
												
												timesToSend1 = Integer.parseInt(times.getText().toString());
										}
										if(interval.getText().toString().equals("")){
												secondInterval1 = 60;
										} else{
												
												secondInterval1 = Long.parseLong(interval.getText().toString());
										}
										final String message = message1;
										final String number = number1;
										final int timesToSend = timesToSend1;
										final long secondInterval = secondInterval1;
									Log.i("annoy","created final vars");
										//above final variables for use in timer task
										final Timer timer = new Timer();
									Log.i("annoy","created final timer");
									
										timer.schedule(new TimerTask(){
														public void sendMessage(String message, String number,PendingIntent pi) {
																SmsManager sms = SmsManager.getDefault();
																sms.sendTextMessage(number,null,message,pi,null);
														}
												
												int counter = 0;
												@Override
												public void run(){
														counter++;
														if(counter >= timesToSend){
																Log.i("annoy","done sending messages");
																timer.cancel();
														}			
														try{
																Intent intent = new Intent(getApplicationContext(),MainActivity.class);
																PendingIntent pi = PendingIntent.getActivity(getApplicationContext(),0,intent,0);
																sendMessage(message,number,pi);
																
																Log.i("annoy","message "+counter+" sent");	
																}catch(Exception e){
																		Log.e("annoy","error in sending messages");
																}
												}
										},0,secondInterval*1000);
								}
						});
    		}
		}
