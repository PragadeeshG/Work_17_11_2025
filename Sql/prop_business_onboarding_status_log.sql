create table if not exists prop_business_onboarding_status_log(
log_id bigint not null,
onboarding_id bigint null,
status_stage varchar(255) null,
status_description varchar(255) null,
submitted_by varchar(255) null,
submitted_string varchar(255) null,
approved_by varchar(255) null,
approved_string varchar(255) null,
remarks varchar(255) null,
status varchar(255) null,
log_status varchar(255) null,
constraint prop_business_onboarding_status_log_pk primary key(log_id));