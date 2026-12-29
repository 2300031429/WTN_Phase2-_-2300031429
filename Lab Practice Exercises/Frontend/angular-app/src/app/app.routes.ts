import {Routes} from '@angular/router';
import {HomeComponent} from './home.component';
import {StudentListComponent} from './student-list.component';
import {StudentFormComponent} from './student-form.component';
import {StudentProfileComponent} from './student-profile.component';
import {LabsComponent} from './labs.component';
export const routes:Routes=[{path:'',redirectTo:'home',pathMatch:'full'},{path:'home',component:HomeComponent},{path:'students',component:StudentListComponent},{path:'students/:id/edit',component:StudentFormComponent},{path:'students/:id',component:StudentProfileComponent},{path:'add-student',component:StudentFormComponent},{path:'labs',component:LabsComponent},{path:'**',redirectTo:'home'}];
